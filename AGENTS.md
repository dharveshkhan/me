# AGENTS.md

## Cursor Cloud specific instructions

This repo is a static front-end learning workspace (plain HTML/CSS in the root and
`CSS/`) plus standalone Python Jupyter notebooks (`*.ipynb`). There is no build
system, package manager, lockfile, or backend service.

### Running the site
- Serve the static files with the Python stdlib server (no dependencies required):
  `python3 -m http.server 8000` from the repo root, then open
  `http://localhost:8000/<page>.html` (e.g. `sbc-validation.html`, `index.html`).
- Do NOT open pages via `file://` if you rely on relative asset paths working the
  same as production; use the HTTP server above.

### Pages
- `index.html` — personal portfolio page (styles in `CSS/styles.css`).
- `sbc-validation.html` — self-contained SBC endpoint parameter validation demo
  (config-driven form; all CSS/JS inlined; no external deps besides Google Fonts).

### Lint / test / build
- No configured lint, automated test, or build tooling exists in this repo.
- "Testing" a page means loading it in a browser and exercising the UI.

### Notebooks
- Jupyter notebooks are independent exercises; running them needs Python 3 with
  `jupyter` and whatever libraries a given notebook imports. They are not part of
  the web-page workflow.
