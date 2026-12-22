#!/usr/bin/env bash
set -euo pipefail

# Generate a Lychee ignore file containing anchored regexes for canonical
# blob/main URLs that are newly added or renamed into the recipe tree on a PR
# and actually referenced by Markdown files in the checkout.

if [ "$#" -lt 3 ]; then
  echo "Usage: $0 <base-sha> <head-sha> <output-ignore-file> [existing-ignore-file]" >&2
  exit 1
fi

base_sha="$1"
head_sha="$2"
out_file="$3"
existing_ignore="${4:-.lycheeignore}"
repo="${GITHUB_REPOSITORY:-checkstyle/checkstyle-openrewrite-recipes}"
branch="${GITHUB_BASE_REF:-main}"
recipe_prefix="src/main/java/org/checkstyle/autofix/recipe/"

if ! [[ "$base_sha" =~ ^[0-9a-f]{40}([0-9a-f]{24})?$ ]]; then
  echo "Invalid base commit SHA: $base_sha" >&2
  exit 1
fi
if ! [[ "$head_sha" =~ ^[0-9a-f]{40}([0-9a-f]{24})?$ ]]; then
  echo "Invalid head commit SHA: $head_sha" >&2
  exit 1
fi
if ! git cat-file -e "${base_sha}^{commit}" 2>/dev/null; then
  echo "Base commit $base_sha is missing from local git history." >&2
  exit 1
fi
if ! git cat-file -e "${head_sha}^{commit}" 2>/dev/null; then
  echo "Head commit $head_sha is missing from local git history." >&2
  exit 1
fi

merge_base="$(git merge-base "$base_sha" "$head_sha")" || {
  echo "Could not compute merge-base between $base_sha and $head_sha." >&2
  exit 1
}

tmp_file="$(mktemp)"
cleanup() {
  rm -f "$tmp_file"
}
trap cleanup EXIT

if [ -f "$existing_ignore" ]; then
  cp -- "$existing_ignore" "$tmp_file"
fi

added_patterns=()

escape_regex() {
  printf '%s' "$1" | sed -e 's/[][(){}.+*?^$|\\]/\\&/g'
}

has_exact_url_in_markdown() {
  local needle="$1"
  local md_file
  while IFS= read -r -d '' md_file; do
    if grep -Fq -- "$needle" "$md_file"; then
      return 0
    fi
  done < <(git ls-files -z -- '*.md')
  return 1
}

while IFS= read -r -d '' status; do
  case "$status" in
    R*|C*)
      IFS= read -r -d '' _old_path
      IFS= read -r -d '' candidate_path
      ;;
    A)
      IFS= read -r -d '' candidate_path
      ;;
    *)
      IFS= read -r -d '' _skip_path
      continue
      ;;
  esac

  case "$candidate_path" in
    "${recipe_prefix}"*.java)
      url="https://github.com/${repo}/blob/${branch}/${candidate_path}"
      if has_exact_url_in_markdown "$url"; then
        added_patterns+=("^$(escape_regex "$url")\$")
      fi
      ;;
  esac
done < <(git diff --name-status -z -M --diff-filter=AR "$merge_base" "$head_sha")

if [ "${#added_patterns[@]}" -gt 0 ]; then
  if [ -s "$tmp_file" ]; then
    last_byte="$(tail -c 1 "$tmp_file" | od -An -tx1 | tr -d ' \n')"
    if [ "$last_byte" != "0a" ]; then
      printf '\n' >> "$tmp_file"
    fi
  fi
  for pattern in "${added_patterns[@]}"; do
    printf '%s\n' "$pattern" >> "$tmp_file"
  done
fi

mv -f -- "$tmp_file" "$out_file"
trap - EXIT
echo "Generated $out_file with ${#added_patterns[@]} PR-only recipe link exclusion(s)."
