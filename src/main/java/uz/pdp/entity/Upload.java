package uz.pdp.entity;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Upload {
    private Integer id;
    private String originalFileName;
    private String generateFilename;
    private String mimeType;
    private Long size;
}
