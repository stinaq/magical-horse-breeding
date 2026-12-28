# magical-horse-breeding

## Branches

Do all new code work on its own branch, cut from the remote's current `main`; `main` only changes through merged pull requests. Before the first edit:

```bash
git fetch origin
git switch --no-track -c <type>/<short-description> origin/main
```

Local `main` and the branch already checked out are often stale or already merged, so start from `origin/main` even when they look current. Stay on the existing branch only when continuing that branch's unmerged work.

## Commits

Always write commit messages in [Conventional Commits](https://www.conventionalcommits.org/) format, with a unicorn emoji opening the description: `<type>(<optional scope>): 🦄 <description>`, e.g. `feat(breeding): 🦄 add foal trait inheritance`. Pull request titles use the same format, because a squash merge turns the title into the commit message on `main`. Use the standard types (`feat`, `fix`, `docs`, `style`, `refactor`, `perf`, `test`, `build`, `ci`, `chore`, `revert`) and mark breaking changes with `!` or a `BREAKING CHANGE:` footer.

Group commits by content, not by when the change was made:

- Each commit holds one logical change. Unrelated changes go in separate commits, even when they sit in the same file.
- Split at the hunk or line level when a file mixes concerns, e.g. a bug fix and an unrelated refactor in one file become two commits. Interactive staging (`git add -p`) isn't available to agents, so stage selected hunks with `git apply --cached <patch>` instead.
- Keep together what belongs together: a feature, its tests and its docs go in one commit.
- Before committing, review `git diff` and plan the groups, then stage and commit each group in turn.

## Agent skills

### Issue tracker

Issues live in GitHub Issues for `stinaq/magical-horse-breeding`, managed with the `gh` CLI. See `docs/agents/issue-tracker.md`.

### Triage labels

Default vocabulary: `needs-triage`, `needs-info`, `ready-for-agent`, `ready-for-human`, `wontfix`. See `docs/agents/triage-labels.md`.

### Domain docs

Single-context: `GLOSSARY.md` and `docs/adr/` at the repo root. See `docs/agents/domain.md`.
