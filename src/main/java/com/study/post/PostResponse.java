package com.study.post;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class PostResponse {
    private Long id;
    private String title;
    private String content;
    private String writer;
    private int viewCnt;                // 조회수
    private Boolean noticeYn;           // 공지여부
    private Boolean delYn;              // 삭제여부
    private LocalDateTime createdDate;  // 생성일시
    private LocalDateTime modifiedDate; // 최종 수정


}
