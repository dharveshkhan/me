# AGENTS.md

## Cursor Cloud specific instructions

This repository is a personal learning workspace containing two independent, unrelated pieces of work:

1. **Static portfolio website** — plain HTML/CSS (no build step). Entry point is `index.html`, styles in `CSS/styles.css`, assets in `Images/`. There is no bundler, framework, package.json, or lockfile.
2. **Python learning notebooks** — several `*.ipynb` files (e.g. `myworkspace.ipynb`, `py_excercise*.ipynb`, `Copy_of_py_excercise5.ipynb`) using `numpy`, `pandas`, and `matplotlib`.

### Running the static website

Serve it with any static file server from the repo root, e.g.:

```
python3 -m http.server 8000
```

Then open `http://localhost:8000/index.html`. There is no build, lint, or test tooling configured for the site.

### Working with the notebooks

Jupyter is installed into the user site (`~/.local/bin`), which is not on `PATH` by default in a fresh shell. Prefix commands accordingly or add it to `PATH`:

```
export PATH="$HOME/.local/bin:$PATH"
jupyter lab            # interactive
# or run a notebook headless:
jupyter nbconvert --to notebook --execute --stdout Copy_of_py_excercise5.ipynb
```

### Notes

- There is no test suite or linter in this repo; "running the app" means serving the static site and/or executing the notebooks.
- The notebooks are exploratory exercises; some cells may reference files or contexts that no longer exist. Running individual clean cells (numpy/pandas basics) is the reliable way to verify the Python environment.
