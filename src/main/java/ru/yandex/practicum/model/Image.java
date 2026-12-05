package ru.yandex.practicum.model;

import lombok.Data;

@Data
public class Image {
    private Long id;
    private Long postId;
    private String originalFileName;
    private String filePath;
}
