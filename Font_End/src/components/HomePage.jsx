import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import axiosClient from "../api/axiosClient";

export default function HomePage() {
  const [message, setMessage] = useState("Welcome to CloueNexus");
  const navigate = useNavigate();

  useEffect(() => {
    async function fetchData() {
      try {
        const res = await axiosClient.get("/api/test/hello");
        setMessage("Welcome to CloudNexus"); // fixed welcome text
      } catch {
        localStorage.removeItem("token");
        navigate("/login");
      }
    }
    fetchData();
  }, [navigate]);

  const logout = () => {
    localStorage.removeItem("token");
    navigate("/login");
  };

  const containerStyle = {
    backgroundColor: "#fff",
    color: "#3578e5", // blue text
    height: "100vh",
    display: "flex",
    flexDirection: "column",
    justifyContent: "center",
    alignItems: "center",
    textAlign: "center",
    margin: 0,
    padding: 0,
  };


  return (
    <div style={containerStyle}>
      <h2 style={{
        fontSize:"5vw",
      }}>{message}</h2>
      {/* <button 
        onClick={logout} 
        style={{
          marginTop: "40px",
          padding: "10px 20px",
          backgroundColor: "#3578e5",
          border: "none",
          borderRadius: "6px",
          color: "#fff",
          fontWeight: "600",
          cursor: "pointer"
        }}
      >
        Logout
      </button> */}
    </div>
  );
}
