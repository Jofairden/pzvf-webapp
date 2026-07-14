import './app.css';
import htmx from 'htmx.org';

// Explicitly attach HTMX to the browser window and initialize it
window.htmx = htmx;
htmx.process(document.body);

// Re-process any newly swapped-in content so HTMX attributes remain active
document.body.addEventListener('htmx:afterSwap', (event) => {
    htmx.process(event.detail.target);
});

console.log("HTMX is successfully initialized and listening!");
