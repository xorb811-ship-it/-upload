package com.tk.board.movie;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovieDTO {
    // 결과 페이지에 뭐 쓸거>? db보고 쓰세용
    private int no;
    private String title;
    private String actor;
    private String img;
    private String story;

}
