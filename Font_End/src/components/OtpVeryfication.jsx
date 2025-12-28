import { useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import axiosClient from "../api/axiosClient";

export default function OtpVerification() {
  const [otp, setOtp] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();
  const location = useLocation();
  const userId = location.state?.userId;

  if (!userId) {
    navigate("/login");
  }

  const handleVerifyOtp = async (e) => {
    e.preventDefault();
    setError("");
    try {
      const res = await axiosClient.post("/api/auth/verify-2fa", { userId, code: otp });
      if (res.data.token) {
        localStorage.setItem("token", res.data.token);
        navigate("/home");
      } else {
        setError("Invalid OTP code");
      }
    } catch {
      setError("Invalid OTP code");
    }
  };

  return (
    <div style={{ maxWidth: "350px", margin: "60px auto", padding: "30px", boxShadow: "0 8px 32px rgba(0,0,0,0.18)", borderRadius: "12px", textAlign: "center", background: "#f9f9ff" }}>
      <h2>OTP Verification</h2>
      {error && <p style={{ color: "red" }}>{error}</p>}
      <form onSubmit={handleVerifyOtp}>
        <input
          placeholder="Enter OTP"
          type="text"
          value={otp}
          onChange={(e) => setOtp(e.target.value)}
          required
          style={{ margin: "10px 0", width: "95%", padding: "10px", borderRadius: "6px", border: "1px solid #bfc4ce", fontSize: "15px" }}
        /><br />
        <button type="submit" style={{ padding: "10px 20px", margin: "18px 0 0 0", width: "100%", background: "#3578e5", color: "#fff", border: "none", borderRadius: "6px", fontWeight: "600", fontSize: "16px", cursor: "pointer" }}>
          Verify OTP
        </button>
      </form>
    </div>
  );
}
