package com.tk.board.review;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;



@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewVO {
    private int no;
    private String title;
    private String txt;
    private Date date;



}
