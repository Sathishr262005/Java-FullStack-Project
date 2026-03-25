import React, { useState } from "react";
import "./App.css";
import Login from "./pages/Login";
import Navbar from "./components/Navbar";
import AddMobile from "./pages/AddMobile";
import MobileList from "./pages/MobileList";

function App() {

  const [isLoggedIn, setIsLoggedIn] = useState(false);

  return (
    <div>

      {!isLoggedIn ? (
        <Login setIsLoggedIn={setIsLoggedIn} />
      ) : (
        <div>
          <Navbar setIsLoggedIn={setIsLoggedIn} />

          <div className="container">
            <AddMobile />
            <MobileList />
          </div>
        </div>
      )}

    </div>
  );
}

export default App;