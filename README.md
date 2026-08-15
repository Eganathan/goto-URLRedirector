# goto

A self-hostable URL redirector built with Kotlin/JS and GitHub Pages. Map short vanity slugs to any URL — great for talks, docs, and sharing links.

```
url.eknath.dev/code  →  https://github.com/eknath
url.eknath.dev/talk  →  https://slides.google.com/...
```

## How it works

GitHub Pages serves `404.html` for every unmatched path. That page loads a compiled Kotlin/JS bundle which reads the slug, looks it up in `redirects.json`, and redirects the browser instantly. Unknown slugs fall back to your root domain.

## Setup

### 1. Fork this repo

### 2. Add your redirects

Edit `redirects.json` at the root of the repo:

```json
{
  "code": "https://github.com/yourname",
  "talk": "https://your-slides-url.com"
}
```

### 3. Configure GitHub Pages

- Go to **Settings → Pages**
- Set source branch to `gh-pages`

### 4. Set a custom domain *(optional)*

Point a subdomain (e.g. `url.yourdomain.com`) to GitHub Pages via a `CNAME` DNS record, then set it in **Settings → Pages → Custom domain**.

### 5. Push to `main`

The GitHub Actions workflow builds the Kotlin/JS bundle and deploys it to `gh-pages` automatically on every push.

## Managing redirects

All redirects live in `redirects.json` — one key per slug:

```json
{
  "slug": "https://destination-url.com"
}
```

Push to `main` and the site updates within ~30 seconds.

## Local build

Requires JDK 17+.

```bash
./gradlew jsBrowserDistribution
```

Output lands in `build/dist/js/productionExecutable/`.

## Tech

- [Kotlin/JS](https://kotlinlang.org/docs/js-overview.html) (IR backend)
- [kotlinx.serialization](https://github.com/Kotlin/kotlinx.serialization)
- [kotlinx.coroutines](https://github.com/Kotlin/kotlinx.coroutines)
- GitHub Pages + GitHub Actions

## License

MIT
