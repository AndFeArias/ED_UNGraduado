import { useEffect, useState } from "react";
import "./Home.css";
import { useNavigate } from "react-router-dom";
import { Button } from "../components/Button";
import { ThemeToggle } from "../components/ThemeToggle";

const API_BASE_URL = "http://localhost:8088/api";

const normalizePlan = (plan) => ({
  id: plan.id ?? plan.idPlan,
  nombre: plan.nombre ?? plan.nomPlan ?? "",
  codigo: plan.codigo ?? (plan.idPlan ? `PLAN-${plan.idPlan}` : plan.codigo),
});

function Home() {
  const [planes, setPlanes] = useState([]);
  const [planSeleccionado, setPlanSeleccionado] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const navigate = useNavigate();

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

  const openPlan = (section = "resumen") => {
    if (planSeleccionado) navigate(`/detalle-plan/${planSeleccionado}/${section}`);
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
          onChange={(event) => setPlanSeleccionado(event.target.value)}
          disabled={loading}
        >
          <option value="" disabled>-- Selecciona un Plan de Estudio --</option>
          {planes.map((plan) => (
            <option key={plan.id} value={plan.id}>{plan.nombre}</option>
          ))}
        </select>
        <Button variant="secondary" onClick={() => setPlanSeleccionado("")}>
          Limpiar
        </Button>
      </div>

      {loading && <p className="home-status">Cargando planes...</p>}
      {error && <p className="home-error">{error}</p>}

      {planSeleccionado && !loading && (
        <div className="home-actions">
          <Button variant="secondary" onClick={() => openPlan("materias")}>
            Ver Malla Completa
          </Button>
          <Button variant="secondary" onClick={() => openPlan("prerrequisitos")}>
            Ver Prerrequisitos
          </Button>
          <Button variant="secondary" onClick={() => openPlan("resumen")}>
            Ver Resumen
          </Button>
          <Button variant="secondary" onClick={() => openPlan("simulacion")}>
            Simular Semestres
          </Button>
        </div>
      )}
    </div>
  );
}

export default Home;
