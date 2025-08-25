package BoardDeTarefasComJava.dto;

import BoardDeTarefasComJava.persistence.entity.BoardColumnKindEnum;

public record BoardColumnInfoDTO(Long id, int order, BoardColumnKindEnum kind) {
}
