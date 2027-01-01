package com.hytsnbr.shiny_colors.constant;

import java.util.Arrays;
import java.util.List;

/** ストア情報定数 */
public enum Store {
    AMAZON_CD("Amazon CD", List.of("Amazon CD"), List.of()),
    AMAZON_MUSIC("Amazon Music", List.of("Amazon Music (Streaming)"), List.of()),
    ANIMATE("animate", List.of("Animate"), List.of()),
    ANIMELO_MIX("animelo mix", List.of("animelomix"), List.of("id")),
    APPLE_MUSIC("Apple Music", List.of("Apple Music"), List.of()),
    ASOBI_STORE("アソビストア", List.of("asobistore"), List.of()),
    AWA("AWA", List.of("AWA"), List.of()),
    A_ON_STORE("A-on STORE", List.of("A-on store"), List.of()),
    A_ON_STORE_POWERED_BY_ASMART(
            "A-on STORE Powered by A!SMART",
            List.of("A-on STORE Powered by A!SMART"),
            List.of("pid")),
    E_ONKYO_MUSIC("e-onkyo music", List.of("Eonkyo"), List.of()),
    GAMERS("GAMERS", List.of("GAMERS"), List.of()),
    HMV("HMV&BOOKS online", List.of("HMV Japan"), List.of()),
    ITUNES("iTunes", List.of("iTunes"), List.of()),
    LINE_MUSIC("LINE MUSIC", List.of("LINE MUSIC"), List.of("target", "item")),
    MORA("mora", List.of("Mora"), List.of()),
    MORA_HIRES("mora", List.of("Mora 2"), List.of()),
    MUSIC_JP("music.jp", List.of("music.jp"), List.of()),
    RAKUTEN_BOOKS_JAPAN("Rakuten ブックス", List.of("Rakuten Books Japan"), List.of()),
    RECOCHOKU("レコチョク", List.of("RECOCHOKU"), List.of()),
    SEVEN_NET("セブンネットショッピング", List.of("7net"), List.of()),
    SOFMAP("ソフマップ", List.of("ソフマップ", "Sofmap"), List.of()),
    SPOTIFY("Spotify", List.of("Spotify"), List.of()),
    TORANOANA("とらのあな", List.of("Toranoana"), List.of()),
    TOWER_RECORDS_MUSIC("TOWER RECORDS MUSIC", List.of("TOWER RECORDS MUSIC"), List.of()),
    TOWER_RECORDS_ONLINE("TOWER RECORDS ONLINE", List.of("Tower Records Online"), List.of()),
    TSUTAYA("TSUTAYA オンラインショッピング", List.of("Tsutaya Online"), List.of()),
    YODOBASHI("ヨドバシ.com", List.of("Yodobashi"), List.of()),
    YOUTUBE_MUSIC("Youtube Music", List.of("YouTube Music"), List.of()),
    KKBOX("KKBOX", List.of("KKBOX"), List.of()),
    ;

    /** ストア名 */
    private final String name;

    /** HTMLから取得した際のストア名 */
    private final List<String> htmlNames;

    /** URLに含むクエリパラメータ名 */
    private final List<String> includeQueryParams;

    /** コンストラクタ */
    Store(String name, List<String> htmlNames, List<String> includeQueryParams) {
        this.name = name;
        this.htmlNames = htmlNames;
        this.includeQueryParams = includeQueryParams;
    }

    /**
     * HTMLから取得したストア名から逆引きする
     *
     * @param htmlName HTMLファイル中に記述されるストア名
     * @return {@link Store}
     * @throws IllegalArgumentException 合致するストアが見つからなかった場合
     */
    public static Store getByHtmlName(String htmlName) {
        return Arrays.stream(Store.values())
                .filter(e -> e.htmlNames.contains(htmlName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid: " + htmlName));
    }

    public String getName() {
        return this.name;
    }

    public List<String> getIncludeQueryParams() {
        return this.includeQueryParams;
    }
}
