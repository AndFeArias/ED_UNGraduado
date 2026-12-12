import { useState } from "react";
import "./DetallePlan.css";
import Resumen from "./Resumen";
import Materias from "./Materias";
import Prerrequisitos from "./Prerrequisitos";
import Simulacion from "./Simulacion";
import { Outlet, useLocation, useNavigate, useParams } from "react-router-dom";
import { TbHome } from "react-icons/tb";
import { ThemeToggle } from "../components/ThemeToggle";

function DetallePlan() {
  const [tab, setTab] = useState("Prerrequisitos");
  const location = useLocation();
  const navigate = useNavigate();
  const { id: planId } = useParams();

  // Detect if we are using nested routes under /plan/... (demo mode) or /detalle-plan/:id/... (URL mode)
  const nestedMode = location.pathname.startsWith("/plan/") || location.pathname.startsWith("/detalle-plan/");

  // activeTab: when in nestedMode derive from pathname, otherwise use local state
  const activeTab = nestedMode
    ? (() => {
        const seg = location.pathname.split('/').filter(Boolean).pop();
        const label = seg ? seg.charAt(0).toUpperCase() + seg.slice(1) : "Prerrequisitos";
        return ["Resumen", "Materias", "Prerrequisitos", "Simulacion"].includes(label)
          ? label
          : "Prerrequisitos";
      })()
    : tab;

  const handleTabClick = (target) => {
    if (nestedMode) {
      const basePath = location.pathname.startsWith("/plan/")
        ? `/plan`
        : `/detalle-plan/${planId}`;
      navigate(`${basePath}/${target.toLowerCase()}`);
    } else {
      setTab(target);
    }
  };

  return (
    <div className="DetallePlan">
      <ThemeToggle />
      <div className="tabs">

        <button
          className="tab-button home-button"
          onClick={() => navigate("/")}
          title="Volver a planes de estudio"
          aria-label="Volver a planes de estudio"
        >
          <TbHome aria-hidden="true" />
        </button>

        <button
        className={`tab-button ${activeTab === "Resumen" ? "active" : ""}`}
        onClick={() => handleTabClick("Resumen")}>
          Resumen
        </button>

        <button
        className={`tab-button ${activeTab === "Materias" ? "active" : ""}`}
        onClick={() => handleTabClick("Materias")}>
          Materias
        </button>

        <button
        className={`tab-button ${activeTab === "Prerrequisitos" ? "active" : ""}`}
        onClick={() => handleTabClick("Prerrequisitos")}>
          Prerrequisitos
        </button>

        <button
        className={`tab-button ${activeTab === "Simulacion" ? "active" : ""}`}
        onClick={() => handleTabClick("Simulacion")}>
          Simulación
        </button>
      </div>

      <div className="tab-content">
        {nestedMode ? (
          <Outlet />
        ) : (
          <>
            {activeTab === "Resumen" && <Resumen planId={planId} />}
            {activeTab === "Materias" && <Materias planId={planId} />}
            {activeTab === "Prerrequisitos" && <Prerrequisitos planId={planId} />}
            {activeTab === "Simulacion" && <Simulacion planId={planId} />}
          </>
        )}
      </div>
    </div>
  );
}

export default DetallePlan;