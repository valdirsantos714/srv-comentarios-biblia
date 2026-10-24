package com.valdirsantos714.biblia.comentarios.dto;

import lombok.Data;
import java.util.List;

@Data
public class DatabaseResponseDTO {
private String fileName;
private String status;
private String locale;
private List commentaries;
}