public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists ===");
        Artist kanyeWest = new Artist("Kanye West", "alternative hip-hop", 2004);
        Artist donToliver = new Artist("Don Toliver", "hip-hop", 2017);
        Artist badArtist = new Artist("  ", null, 1500);
        System.out.println(kanyeWest);
        System.out.println(donToliver);
        System.out.println("Invalid artist: " + badArtist);

        System.out.println("\n=== Songs ===");
        Song s1 = new Song("530", kanyeWest, 122);
        Song s2 = new Song("All of the Lights", kanyeWest, 300);       // same artist object as s1
        Song s3 = new Song("Amina Shamshidinova", donToliver, 198);
        Song s4 = new Song("No Pole", donToliver, 187);
        Song badSong = new Song(null, null, -5);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println("Invalid song: " + badSong);
        System.out.println("s1 and s2 have the same artist object: "
                + (s1.getArtist() == s2.getArtist()));

        System.out.println("\n=== Playlists ===");
        Playlist morning = new Playlist("Morning", 5);
        Playlist gym = new Playlist("Gym", 3);
        morning.add(s1);
        morning.add(s2);
        morning.add(s4);
        gym.add(s3);
        gym.add(s4);                                       // s4 is shared
        System.out.println("Add the same song twice: " + morning.add(s1));

        morning.playAll();
        morning.playAll();
        gym.playAll();
        s1.like();
        s4.like();
        s4.like();
        s3.like();
        System.out.println("Like without a free play (s3): " + s3.like());

        morning.printReport();
        gym.printReport();

        System.out.println("\n=== Shared song ===");
        System.out.println("Plays of s4 in Morning: " + morning.get(2).getPlays());
        System.out.println("Plays of s4 in Gym:     " + gym.get(1).getPlays());
        System.out.println("Same object: " + (morning.get(2) == gym.get(1)));
        System.out.printf("Like rate of s4: %.2f%n", s4.likeRate());

        System.out.println("\n=== moveUp, remove, mostPlayed ===");
        morning.moveUp(2);
        System.out.println("After moveUp(2):");
        morning.printReport();
        Song removed = morning.remove(0);
        System.out.println("Removed: " + removed.getTitle());
        morning.printReport();
        System.out.println("Most played in Morning: " + morning.mostPlayed().getTitle());
        System.out.println("Most played in Gym: " + gym.mostPlayed().getTitle());

        System.out.println("\n=== getSongs() returns a copy ===");
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("Changed copy[0] to null");
        System.out.println("First song in playlist is still: " + morning.get(0).getTitle());
        System.out.println("Count in playlist is still: " + morning.getCount());
    }
}