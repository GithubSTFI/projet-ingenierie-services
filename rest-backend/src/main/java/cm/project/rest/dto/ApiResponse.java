package cm.project.rest.dto;

// d:/Bureau/Dev-ing-service/rest-backend/src/main/java/cm/project/rest/dto/ApiResponse.java

/**
 * DTO générique pour toutes les réponses de l'API REST.
 * Format uniforme : { "success": true/false, "message": "...", "data": {...} }
 *
 * @param <T> Le type des données renvoyées
 */
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;

    // --- Constructeurs ---
    public ApiResponse() {}

    public ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    /**
     * Méthode utilitaire pour générer une réponse de succès.
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data);
    }

    /**
     * Méthode utilitaire pour générer une réponse d'erreur.
     */
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message, null);
    }

    // --- Getters & Setters ---
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
}
