import { Link } from "react-router";

function NotFoundPage() {
  return (
    <section className="hero">
      <div className="crest">🗝️</div>
      <h2>Seite nicht gefunden</h2>
      <p className="muted">Diese Adresse gibt es im Auktionshaus nicht.</p>
      <Link className="btn btn-primary" to="/">
        Zur Startseite
      </Link>
    </section>
  );
}

export default NotFoundPage;
