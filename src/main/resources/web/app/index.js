import './app.css';
import htmx from 'htmx.org';

// Explicitly attach HTMX to the browser window and initialize it
window.htmx = htmx;
htmx.process(document.body);

console.log("HTMX is successfully initialized and listening!");
