# Frontend Mentor - Article preview component solution

This is a solution to the [Article preview component challenge on Frontend Mentor](https://www.frontendmentor.io/challenges/article-preview-component-dYBN_pYFT).

## Table of contents

- [Overview](#overview)
  - [The challenge](#the-challenge)
  - [Links](#links)
- [My process](#my-process)
  - [Built with](#built-with)
  - [What I learned](#what-i-learned)
  - [Continued development](#continued-development)
  - [AI Collaboration](#ai-collaboration)
- [Author](#author)

## Overview

### The challenge

Users should be able to:

- View the optimal layout for the component depending on their device's screen size
- See the social media share links when they click the share icon

### Links

- Live Site URL: [https://naoki-takami0120.github.io/learning/frontend/article-preview-component-master/](https://naoki-takami0120.github.io/learning/frontend/article-preview-component-master/)

## My process

### Built with

- Semantic HTML5 markup
- CSS custom properties
- Flexbox
- Mobile-first workflow
- BEM naming
- Vanilla JavaScript

### What I learned

- **`position: relative` and `absolute`:** An `absolute` element is placed from the nearest parent that has `position`. On mobile the share menu is placed from `.card`. On desktop I made `.card__author-meta` `relative`, so the tooltip is placed from the share button's row. An `absolute` element can also be the base for its own children, so the tooltip's `::after` arrow is placed from the tooltip.
- **`overflow: hidden` cuts the tooltip:** I used it to round the image corners. On desktop the tooltip goes outside the card, so I changed it to `overflow: visible` and put `border-radius` on the image and the content instead.
- **`margin` is outside the box:** `min-height: 100vh` plus `margin` made the page scroll. With `box-sizing: border-box`, `padding` on the same element stays inside 100vh.
- **Images are inline by default:** There was a small gap under the image. `display: block` removed it.
- **`margin-left: auto` in Flexbox:** It takes all the free space, so the share button moves to the right end.
- **SVG color:** CSS can't change the color of an SVG in `<img>`. I put the SVG inline and used `fill="currentColor"`, so the button's `color` changes the icon.
- **JavaScript only switches a class:** The styles live in CSS. `classList.toggle()` returns `true` or `false`, so I used it for `aria-expanded` too.

```js
shareBtn.addEventListener("click", function () {
  this.classList.toggle("active");
  const active = snsButtons.classList.toggle("active");
  this.setAttribute("aria-expanded", active);
});
```

### Continued development

- Close the share menu when the user clicks outside the card.
- Use `transform: translateX(-50%)` for centering instead of calculating numbers by hand.

### AI Collaboration

- I used Claude Code as a mentor. It reviewed my code after each step and gave me hints instead of answers.
- What worked well: asking "why?" about numbers (for example, why the button top is 36px from the bottom). Knowing the reason helped me fix things myself.
- What didn't work well: one hint said `z-index` needs `position`, but it already worked on a flex item. The hint was not exact, but it taught me that flex items are a special case.

## Author

- Frontend Mentor - [@naoki-takami0120](https://www.frontendmentor.io/profile/naoki-takami0120)
