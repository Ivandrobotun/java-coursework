import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/** Лабораторна робота № 12. Множини HashSet та асоціативні масиви Map. Варіант 4. */
public class Lab12 {
    static final class Comment {
        final long id;
        final String text;
        final int likes;
        final int dislikes;

        Comment(long id, String text, int likes, int dislikes) {
            this.id = id;
            this.text = text;
            this.likes = likes;
            this.dislikes = dislikes;
        }

        // Два користувачі можуть залишити однаковий текст.
        @Override
        public boolean equals(Object other) {
            return other instanceof Comment && id == ((Comment) other).id;
        }

        @Override
        public int hashCode() {
            return Long.hashCode(id);
        }
    }

    static final class Video {
        final String title;
        final String url;
        final long views;
        final int likes;
        final int dislikes;
        final Set<Comment> comments = new HashSet<>();

        Video(String title, String url, long views, int likes, int dislikes) {
            this.title = title;
            this.url = Objects.requireNonNull(url);
            this.views = views;
            this.likes = likes;
            this.dislikes = dislikes;
        }

        // Адреса відео не залежить від його статистики.
        @Override
        public boolean equals(Object other) {
            return other instanceof Video && url.equals(((Video) other).url);
        }

        @Override
        public int hashCode() {
            return url.hashCode();
        }
    }

    static final class VideoBlog {
        final String blogger;
        final Set<Video> videos = new HashSet<>();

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
        Set<Video> mostDislikedVideos() {
            Set<Video> result = new HashSet<>();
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

        // 4. Для кожної URL-адреси обчислюємо суму лайків коментарів.
        Map<String, Long> commentLikesByUrl() {
            Map<String, Long> totals = new HashMap<>();
            for (Video video : videos) {
                long sum = 0;
                for (Comment comment : video.comments) {
                    sum += comment.likes;
                }
                totals.put(video.url, sum);
            }
            return totals;
        }
    }

    public static void main(String[] args) {
        VideoBlog blog = new VideoBlog("Іван");

        Video wifi = new Video("Як працює Wi-Fi", "https://example.com/wifi", 1250, 80, 3);
        wifi.comments.add(new Comment(1, "Чому на кухні слабший сигнал?", 80, 1));
        wifi.comments.add(new Comment(2, "Допомогла зміна каналу.", 14, 0));

        Video fiber = new Video("Оптика в квартирі", "https://example.com/fiber", 2100, 95, 7);
        fiber.comments.add(new Comment(3, "А як заживити термінал від павербанка?", 110, 2));

        Video antenna = new Video("Що таке антена", "https://example.com/antenna", 1650, 130, 7);

        blog.videos.add(wifi);
        blog.videos.add(fiber);
        blog.videos.add(antenna);

        // Повторно додаємо інші об’єкти з уже наявними URL та id.
        boolean addedVideo = blog.videos.add(new Video("Копія", wifi.url, 1250, 80, 3));
        boolean addedComment = wifi.comments.add(new Comment(1, "Чому на кухні слабший сигнал?", 80, 1));

        System.out.println("Відеоблогер — " + blog.blogger);
        System.out.println("Повторно додано відео — " + (addedVideo ? "так" : "ні"));
        System.out.println("Повторно додано коментар — " + (addedComment ? "так" : "ні"));
        System.out.println("1. Загальна кількість переглядів — " + blog.totalViews());
        System.out.println("2. Чи є коментар, що має більше лайків за своє відео? "
                + (blog.hasCommentWithMoreLikes() ? "Так" : "Ні"));
        Set<Video> result = blog.mostDislikedVideos();
        System.out.println("3. Кількість відео з найбільшим числом дизлайків — " + result.size());
        for (Video video : result) {
            System.out.println("   «" + video.title + "» — " + video.dislikes);
        }

        Map<String, Long> totals = blog.commentLikesByUrl();
        System.out.println("4. Сума лайків коментарів за URL відео");
        for (Video video : blog.videos) {
            System.out.println("   " + video.url + " — " + totals.get(video.url));
        }
    }
}
