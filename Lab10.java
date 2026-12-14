import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** Лабораторна робота № 10. Колекції. Списки. Варіант 4. */
public class Lab10 {
    static class Comment {
        final String text;
        final int likes;
        final int dislikes;

        Comment(String text, int likes, int dislikes) {
            this.text = text;
            this.likes = likes;
            this.dislikes = dislikes;
        }
    }

    static class Video {
        final String title;
        final String url;
        final long views;
        final int likes;
        final int dislikes;
        final List<Comment> comments = new ArrayList<>();

        Video(String title, String url, long views, int likes, int dislikes) {
            this.title = title;
            this.url = url;
            this.views = views;
            this.likes = likes;
            this.dislikes = dislikes;
        }
    }

    static class VideoBlog {
        final String blogger;
        final List<Video> videos = new ArrayList<>();

        VideoBlog(String blogger) {
            this.blogger = blogger;
        }

        // 1 (b). Типізований ітератор.
        long totalViews() {
            long total = 0;
            Iterator<Video> iterator = videos.iterator();
            while (iterator.hasNext()) {
                Video video = iterator.next();
                total += video.views;
            }
            return total;
        }

        // 2 (c). Типізовані цикли for-each.
        boolean hasCommentWithMoreLikes() {
            for (Video video : videos) {
                for (Comment comment : video.comments) {
                    if (comment.likes > video.likes) {
                        return true;
                    }
                }
            }
            return false;
        }

        // 3 (a). За умовою нетипізованим є лише ітератор.
        List<Video> mostDislikedVideos() {
            List<Video> result = new ArrayList<>();
            @SuppressWarnings("rawtypes")
            Iterator iterator = videos.iterator();
            int maxDislikes = -1;
            while (iterator.hasNext()) {
                Video video = (Video) iterator.next();
                if (video.dislikes > maxDislikes) {
                    maxDislikes = video.dislikes;
                    result.clear();
                }
                if (video.dislikes == maxDislikes) {
                    result.add(video);
                }
            }
            return result;
        }
    }

    public static void main(String[] args) {
        VideoBlog blog = new VideoBlog("Іван");

        Video wifi = new Video("Як працює Wi-Fi", "https://example.com/wifi", 1250, 80, 3);
        wifi.comments.add(new Comment("Чому на кухні слабший сигнал?", 80, 1));
        wifi.comments.add(new Comment("Допомогла зміна каналу.", 14, 0));

        Video fiber = new Video("Оптика в квартирі", "https://example.com/fiber", 2100, 95, 7);
        fiber.comments.add(new Comment("А як заживити термінал від павербанка?", 110, 2));

        Video antenna = new Video("Що таке антена", "https://example.com/antenna", 1650, 130, 7);

        blog.videos.add(wifi);
        blog.videos.add(fiber);
        blog.videos.add(antenna);

        System.out.println("Відеоблогер — " + blog.blogger);
        System.out.println("1. Загальна кількість переглядів — " + blog.totalViews());
        System.out.println("2. Чи є коментар, що має більше лайків за своє відео? "
                + (blog.hasCommentWithMoreLikes() ? "Так" : "Ні"));
        List<Video> result = blog.mostDislikedVideos();
        System.out.println("3. Кількість відео з найбільшим числом дизлайків — " + result.size());
        for (Video video : result) {
            System.out.println("   «" + video.title + "» — " + video.dislikes);
        }
    }
}
