
package com.college.noticeboard;

public class Notice {

    private String title;
    private String description;

    public Notice(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public void displayNotice() {
        System.out.println("Notice Title: " + title);
        System.out.println("Description: " + description);
        System.out.println("--------------------------------");
    }
}
