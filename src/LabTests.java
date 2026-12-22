public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        Artist kanyeWest = new Artist("Kanye West", "alternative hip-hop", 2004);
        Artist donToliver = new Artist("Don Toliver", "hip-hop", 2017);
        Song s1 = new Song("530", kanyeWest, 122);
        Song s2 = new Song("All of the Lights", kanyeWest, 300);

        // NORMAL
        check("normal: artist toString",
                kanyeWest.toString().equals("Kanye West (alternative hip-hop, since 2004)"));
        check("normal: duration 122 -> 2:02", s1.duration().equals("2:02"));
        s1.play();
        s1.play();
        check("normal: like after play", s1.like() && s1.getLikes() == 1);
        check("normal: likeRate 1/2 = 0.5", s1.likeRate() == 0.5);
        Playlist p = new Playlist("Test", 5);
        p.add(s1);
        p.add(s2);
        check("normal: totalSeconds 122 + 300 = 422", p.totalSeconds() == 422);

        // BOUNDARY
        check("boundary: year 1900 kept", new Artist("Don Toliver", "hip-hop", 1900).getDebutYear() == 1900);
        check("boundary: year 2026 kept", new Artist("Don Toliver", "hip-hop", 2026).getDebutYear() == 2026);
        check("boundary: 3600 seconds kept", new Song("No Pole", donToliver, 3600).getSeconds() == 3600);
        check("boundary: capacity 0 -> 1", new Playlist("Gym", 0).getCapacity() == 1);
        check("boundary: capacity 500 -> 100", new Playlist("Gym", 500).getCapacity() == 100);
        check("boundary: isActiveIn debut year", kanyeWest.isActiveIn(2004));
        Playlist small = new Playlist("Small", 1);
        small.add(s1);
        check("boundary: add to full playlist", !small.add(s2));
        check("boundary: moveUp(0) is false", !p.moveUp(0));

        // INVALID
        Artist bad = new Artist(null, "  ", 3000);
        check("invalid: unknown artist", bad.getName().equals("Unknown artist")
                && bad.getGenre().equals("other") && bad.getDebutYear() == 0);
        check("invalid: unknown year -> not active", !bad.isActiveIn(2026));
        Song badSong = new Song("", null, 0);
        check("invalid: song defaults", badSong.getTitle().equals("Untitled")
                && badSong.getArtist().getName().equals("Unknown artist")
                && badSong.duration().equals("-:--"));
        check("invalid: like without plays", !badSong.like() && badSong.getLikes() == 0);
        check("invalid: likeRate with no plays", badSong.likeRate() == 0.0);
        check("invalid: add null", !p.add(null));
        check("invalid: add duplicate", !p.add(s1));
        check("invalid: get(-1) is null", p.get(-1) == null);
        check("invalid: remove(10) is null", p.remove(10) == null && p.getCount() == 2);

        // COPY
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("copy: changing getSongs() does not change playlist", p.get(0) == s1);
        check("copy: getSongs() length equals count", p.getSongs().length == p.getCount());

        // REMOVE WITHOUT GAPS
        p.add(new Song("No Pole", donToliver, 187));
        Song r = p.remove(0);
        check("remove shifts songs left", r == s1 && p.get(0) == s2
                && p.getCount() == 2 && p.get(2) == null);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}