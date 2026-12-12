const BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8088/api';

export const apiService = {
  // Obtener todas las materias o por plan de estudio
  async getMaterias(planId = '') {
    const endpoint = planId ? `/planes/${planId}/materias` : '/materias';
    const response = await fetch(`${BASE_URL}${endpoint}`);
    if (!response.ok) throw new Error('Error al cargar las materias');
    return response.json();
  },

  // Obtener créditos del plan (PlanCreditosDTO)
  async getPlanCreditos(planId) {
    const response = await fetch(`${BASE_URL}/planes/creditos`);
    if (!response.ok) throw new Error('Error al obtener el plan de créditos');
    const planes = await response.json();
    return planes.find((plan) => String(plan.idPlan) === String(planId)) ?? null;
  },

  // Calcular semestre usando la estructura de Kahn (KahnSemesterCalculator)
  async calcularSemestres(planId, materiasAprobadas) {
    const params = new URLSearchParams({
      max: String(materiasAprobadas?.length ?? 5),
    });
    const response = await fetch(`${BASE_URL}/planes/${planId}/semestres?${params}`);
    if (!response.ok) throw new Error('Error al calcular la ruta de semestres');
    return response.json();
  }
};