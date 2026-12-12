import { useEffect, useState } from "react";
import "./Home.css";
import { Button } from "../components/Button";
import { ThemeToggle } from "../components/ThemeToggle";
import Materias from "./Materias";
import Prerrequisitos from "./Prerrequisitos";
import Resumen from "./Resumen";
import Simulacion from "./Simulacion";

const API_BASE_URL = "http://localhost:8088/api";

const normalizePlan = (plan) => ({
  id: plan.id ?? plan.idPlan,
  nombre: plan.nombre ?? plan.nomPlan ?? "",
  codigo: plan.codigo ?? (plan.idPlan ? `PLAN-${plan.idPlan}` : plan.codigo),
});

function Home() {
  const [planes, setPlanes] = useState([]);
  const [planSeleccionado, setPlanSeleccionado] = useState("");
  const [seccionActiva, setSeccionActiva] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  useEffect(() => {
    fetchPlanes();
  }, []);

  const fetchPlanes = async () => {
    try {
      setLoading(true);
      const response = await fetch(`${API_BASE_URL}/planes`);
      if (!response.ok) throw new Error("Error al cargar planes");
      const data = await response.json();
      setPlanes(data.map(normalizePlan));
    } catch (error) {
      console.error("Error:", error);
      setError("No se pudieron cargar los planes.");
    } finally {
      setLoading(false);
    }
  };

  const openSection = (section) => {
    if (planSeleccionado) setSeccionActiva(section);
  };

  const clearSelection = () => {
    setPlanSeleccionado("");
    setSeccionActiva(null);
  };

  return (
    <div className="Home">
      <ThemeToggle />
      <header className="home-header">
        <h1>UNGraduado</h1>
      </header>

      <p className="home-intro">
        Selecciona tu plan de estudio y elige qué deseas hacer:
      </p>

      <div className="plan-selector">
        <select
          value={planSeleccionado}
          onChange={(event) => {
            setPlanSeleccionado(event.target.value);
            setSeccionActiva(null);
          }}
          disabled={loading}
        >
          <option value="" disabled>-- Selecciona un Plan de Estudio --</option>
          {planes.map((plan) => (
            <option key={plan.id} value={plan.id}>{plan.nombre}</option>
          ))}
        </select>
        <Button variant="secondary" onClick={clearSelection}>
          Limpiar
        </Button>
      </div>

      {loading && <p className="home-status">Cargando planes...</p>}
      {error && <p className="home-error">{error}</p>}

      {planSeleccionado && !loading && (
        <div className="home-actions">
          <Button
            variant={seccionActiva === "resumen" ? "primary" : "secondary"}
            onClick={() => openSection("resumen")}
          >
            Resumen
          </Button>
          <Button
            variant={seccionActiva === "materias" ? "primary" : "secondary"}
            onClick={() => openSection("materias")}
          >
            Malla Completa
          </Button>
          <Button
            variant={seccionActiva === "prerrequisitos" ? "primary" : "secondary"}
            onClick={() => openSection("prerrequisitos")}
          >
            Prerrequisitos
          </Button>
          
          <Button
            variant={seccionActiva === "simulacion" ? "primary" : "secondary"}
            onClick={() => openSection("simulacion")}
          >
            Simular Semestres
          </Button>
        </div>
      )}

      {planSeleccionado && seccionActiva && (
        <section className="home-section">
          {seccionActiva === "materias" && <Materias planId={planSeleccionado} />}
          {seccionActiva === "prerrequisitos" && <Prerrequisitos planId={planSeleccionado} />}
          {seccionActiva === "resumen" && <Resumen planId={planSeleccionado} />}
          {seccionActiva === "simulacion" && <Simulacion planId={planSeleccionado} />}
        </section>
      )}
    </div>
  );
}

export default Home;
