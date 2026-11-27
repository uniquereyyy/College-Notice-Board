
package com.college.noticeboard;

import java.util.ArrayList;

public class NoticeBoard {

    public static void main(String[] args) {

        ArrayList<Notice> notices = new ArrayList<>();

        notices.add(new Notice(
            "College Reopening",
            "College will reopen on Monday."
        ));

        notices.add(new Notice(
            "Internal Examinations",
            "Internal examinations begin next week."
        ));

        notices.add(new Notice(
            "Technical Fest",
            "Registration is open for the annual technical fest."
        ));

        System.out.println("================================");
        System.out.println("      COLLEGE NOTICE BOARD      ");
        System.out.println("================================");

        for (Notice notice : notices) {
            notice.displayNotice();
        }

        System.out.println("Welcome to College Notice Board!");
    }
}
