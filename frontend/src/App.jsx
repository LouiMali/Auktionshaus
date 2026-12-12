import { useState } from "react";
import { Routes, Route } from "react-router";
import Layout from "./components/Layout";
import RequireLogin from "./components/RequireLogin";
import StartPage from "./pages/StartPage";
import MarketPage from "./pages/MarketPage";
import AuctionPage from "./pages/AuctionPage";
import ItemsPage from "./pages/ItemsPage";
import NewItemPage from "./pages/NewItemPage";
import EditItemPage from "./pages/EditItemPage";
import NewAuctionPage from "./pages/NewAuctionPage";
import LoginPage from "./pages/LoginPage";
import RegisterPage from "./pages/RegisterPage";
import NotFoundPage from "./pages/NotFoundPage";

function App() {
  const [isLoggedIn, setIsLoggedIn] = useState(false);

  function handleLogin() {
    setIsLoggedIn(true);
  }

  function handleLogout() {
    setIsLoggedIn(false);
  }

  return (
    <Routes>
      <Route element={<Layout />}>
        <Route path="/" element={<StartPage />} />
        <Route path="/market" element={<MarketPage />} />
        <Route path="/auctions/:id" element={<AuctionPage />} />
        <Route path="/items" element={<ItemsPage isLoggedIn={isLoggedIn} />} />
        <Route
          path="/login"
          element={
            <LoginPage
              isLoggedIn={isLoggedIn}
              onLogin={handleLogin}
              onLogout={handleLogout}
            />
          }
        />
        <Route path="/register" element={<RegisterPage />} />
        <Route element={<RequireLogin isLoggedIn={isLoggedIn} />}>
          <Route path="/items/new" element={<NewItemPage />} />
          <Route path="/items/:id/edit" element={<EditItemPage />} />
          <Route path="/items/:id/auction" element={<NewAuctionPage />} />
        </Route>
        <Route path="*" element={<NotFoundPage />} />
      </Route>
    </Routes>
  );
}

export default App;
