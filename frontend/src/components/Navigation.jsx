import { NavLink } from "react-router";

function Navigation() {
  return (
    <nav>
      <NavLink to="/" end>Start</NavLink>
      <NavLink to="/market">Markt</NavLink>
      <NavLink to="/items">Katalog</NavLink>
      <NavLink to="/login">Login</NavLink>
    </nav>
  );
}

export default Navigation;
