package org.example;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EngineeringController {

    private final ChatClient chatClient;
    private final PlanService planService;

    // Inyectamos el ChatModel y nuestro PlanService actualizado
    public EngineeringController(ChatModel chatModel, PlanService planService) {
        this.chatClient = ChatClient.builder(chatModel).build();
        this.planService = planService;
    }

    @GetMapping("/preguntar")
    public String hablarConIngeniero(@RequestParam String mensaje) {
        try {
            // 1. Obtenemos los datos sincronizados del Service
            CareerData progreso = planService.leerProgreso();
            String roadmap = planService.obtenerPlanMaestro();

            // 2. Construimos el System Prompt con los campos de "referencia" que integraste
            String systemPrompt = String.format(
                    "Eres un mentor Senior de Ingeniería. Contexto del Roadmap: %s. " +
                            "Datos del Estudiante: %s está en el Año %d, Mes %d. " +
                            "Progreso actual: %d%%. Deuda técnica identificada: %s. " +
                            "Instrucción: Responde a la duda del estudiante basándote en su nivel actual.",
                    roadmap,
                    progreso.studentName(),
                    progreso.currentYear(),
                    progreso.currentMonth(),
                    progreso.progresoPorcentaje(),
                    progreso.deudaTecnicaDetectada()
            );

            // 3. Llamada a la IA
            return chatClient.prompt()
                    .system(systemPrompt)
                    .user(mensaje)
                    .call()
                    .content();

        } catch (Exception e) {
            // Manejo específico para el error de cuota (429) que experimentaste
            if (e.getMessage().contains("429") || e.getMessage().contains("quota")) {
                return "⚠️ [Límite de API] Has alcanzado el límite de mensajes gratuitos de Gemini. " +
                        "Por favor, espera unos 30 segundos antes de volver a intentar.";
            }
            // Error genérico para otros fallos
            return "❌ Error interno: " + e.getMessage();
        }
    }
}