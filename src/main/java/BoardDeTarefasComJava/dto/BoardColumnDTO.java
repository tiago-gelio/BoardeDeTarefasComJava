package BoardDeTarefasComJava.dto;

import BoardDeTarefasComJava.persistence.entity.BoardColumnKindEnum;

public record BoardColumnDTO(Long id, String name, BoardColumnKindEnum kind, int cardsAmount) {
}
