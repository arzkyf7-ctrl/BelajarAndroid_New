package com.example.belajarandroid_new;

public class gamelist_item {
    private String namagame;
    private String developer;
    private String rating;
    private int gamePic;
    private String desc;

    public gamelist_item(String namagame, String developer, String rating, int gamePic, String desc) {
        this.namagame = namagame;
        this.developer = developer;
        this.rating = rating;
        this.gamePic = gamePic;
        this.desc = desc;
    }

    public String getNamagame() {
        return namagame;
    }

    public String getDeveloper() {
        return developer;
    }

    public String getRating() {
        return rating;
    }

    public int getGamePic() {
        return gamePic;
    }

    public String getDesc() {
        return desc;
    }
}
