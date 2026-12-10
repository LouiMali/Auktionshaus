import { Link } from "react-router";
import Navigation from "./Navigation";

function AppHeader() {
  return (
    <header>
      <div className="row">
        <Link to="/" className="brand">
          <b>
            Auktions<span>haus</span>
          </b>
        </Link>
        <span className="spacer"></span>
        <Navigation />
      </div>
    </header>
  );
}

export default AppHeader;
