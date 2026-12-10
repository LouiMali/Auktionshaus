import { Link } from "react-router";

const steps = [
  { icon: "📜", title: "Katalog", text: "Jedes Item hat eine Kategorie, eine Seltenheit und einen Grundwert." },
  { icon: "⏳", title: "Auktion", text: "Ein Item kommt mit Startpreis und Dauer auf den Markt." },
  { icon: "🪙", title: "Bieten", text: "Jedes Gebot liegt mindestens 5 Prozent über dem letzten." },
];

function StartPage() {
  return (
    <>
      <section className="hero">
        <div className="crest">⚖️</div>
        <h1>
          Willkommen im <span>Auktionshaus</span>
        </h1>
        <p>
          Schwerter, Tränke und Schätze wechseln hier den Besitzer. Wer am
          meisten bietet, bevor die Zeit abläuft, bekommt das Item.
        </p>
        <div className="row">
          <Link className="btn btn-primary btn-lg" to="/market">
            Zum Markt
          </Link>
          <Link className="btn btn-ghost btn-lg" to="/items">
            Katalog ansehen
          </Link>
        </div>
      </section>

      <div className="steps">
        {steps.map((step) => (
          <div key={step.title} className="card">
            <div className="crest">{step.icon}</div>
            <h3>{step.title}</h3>
            <p className="muted">{step.text}</p>
          </div>
        ))}
      </div>
    </>
  );
}

export default StartPage;
