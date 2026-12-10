import { useState, useEffect } from "react";
import { remainingTime } from "../format";

// Zählt jede Sekunde herunter. Die Zeit kommt von der Uhr des Browsers,
// ob die Auktion wirklich vorbei ist, entscheidet der Server.
function Countdown({ endsAt }) {
  const [now, setNow] = useState(() => Date.now());

  useEffect(() => {
    const timer = setInterval(() => setNow(Date.now()), 1000);
    return () => clearInterval(timer);
  }, []);

  const left = new Date(endsAt).getTime() - now;
  let className = "countdown";
  if (left <= 0) {
    className += " over";
  } else if (left < 60000) {
    className += " urgent";
  }

  return <span className={className}>⏳ {remainingTime(endsAt, now)}</span>;
}

export default Countdown;
