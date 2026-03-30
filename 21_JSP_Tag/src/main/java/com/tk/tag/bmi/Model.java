package com.tk.tag.bmi;

import javax.servlet.http.HttpServletRequest;
import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import java.io.IOException;

public class Model {
    public static void calBmi(HttpServletRequest request) throws IOException {
        String path = request.getServletContext().getRealPath("uploadFile");
        System.out.println(path);

        MultipartRequest mr = new MultipartRequest(request, path, 1024 * 1024 * 20, "utf-8", new DefaultFileRenamePolicy());

        String n = mr.getParameter("name");
        Double h2 = Double.parseDouble((mr.getParameter("height")));
        Double weight = Double.parseDouble((mr.getParameter("weight")));

        String img = mr.getFilesystemName("pic");

        double height = h2 / 100.0;
        double bmi = weight / (height * height);
        String status = "고도비만";

        if (bmi < 18.5) {
            status = "저체중";
        } else if (bmi < 23) {
            status = "정상체중";
        } else if (bmi < 25) {
            status = "과체중";
        } else if (bmi < 30) {
            status = "비만";
        }

        String bmiS = String.format("%.1f", bmi);

        BmiInfo bi = new BmiInfo();
        bi.setBmiS(bmiS);
        bi.setImg(img);
        bi.setName(n);
        bi.setWeight(weight);
        bi.setHeight(h2);
        bi.setStatus(status);

        request.setAttribute("bmi", bi);


    }
}
