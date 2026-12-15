package io.github.davideviola.model.dto;

import java.util.List;

public record PublicCommentResult(int idCommento, List<NotificationTarget> utentiDaNotificare) {
}
