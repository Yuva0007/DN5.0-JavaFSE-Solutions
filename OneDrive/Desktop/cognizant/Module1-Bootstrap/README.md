Bootstrap 5 Exercises — Module

Files:
- index.html — CDN-based demo showcasing grid, navbar, forms, buttons, cards, modal, accordion, icons.
- local-usage.html — instructions to use downloaded Bootstrap files.
- package.json — dev dependencies and a Sass build script.
- scss/_custom-variables.scss — example overrides for Bootstrap variables (place in scss/).

Quick start (CDN):
- Open `index.html` in a browser (or run a local server):

  python -m http.server 8000

  Then visit http://localhost:8000/Module1-Bootstrap/index.html

Local/npm setup:
1. Run `npm install` inside `Module1-Bootstrap`.
2. Edit `scss/_custom-variables.scss` to change `$primary` or `$border-radius`.
3. Use Sass to compile: `npm run build:sass` (requires `sass` installed).

Notes on Sass customization:
- To fully recompile Bootstrap with custom variables, install Bootstrap source and import Bootstrap's SCSS entry, then compile.
