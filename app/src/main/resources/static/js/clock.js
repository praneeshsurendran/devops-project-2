const timeElement = document.querySelector("#current-time");
const dateElement = document.querySelector("#current-date");

const timeFormatter = new Intl.DateTimeFormat(undefined, {
    hour: "2-digit",
    minute: "2-digit",
    second: "2-digit"
});
const dateFormatter = new Intl.DateTimeFormat(undefined, {
    weekday: "long",
    year: "numeric",
    month: "long",
    day: "numeric"
});

async function refreshTime() {
    try {
        const response = await fetch("/api/time", { cache: "no-store" });
        if (!response.ok) throw new Error("Time request failed");

        const { currentTime } = await response.json();
        const now = new Date(currentTime);
        timeElement.textContent = timeFormatter.format(now);
        dateElement.textContent = dateFormatter.format(now);
    } catch {
        timeElement.textContent = "Time unavailable";
        dateElement.textContent = "Please refresh the page to try again.";
    }
}

refreshTime();
window.setInterval(refreshTime, 1000);
