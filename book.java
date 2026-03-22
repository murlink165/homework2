/**
 * 图书实体类（POJO）
 */
public class book {
    // 图书唯一 ID
    private int id;
    // 图书标题
    private String title;
    // 图书体裁
    private String genre;

    // 构造方法
    public book(int id, String title, String genre) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("图书标题不能为空");
        }
        this.id = id;
        this.title = title;
        this.genre = genre;
    }

    // getter 和 setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("图书标题不能为空");
        }
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    // 重写 toString，方便打印图书信息
    @Override
    public String toString() {
        return "图书{" +
                "ID=" + id +
                ", 标题='" + title + '\'' +
                ", 体裁='" + genre + '\'' +
                '}';
    }

    // Deleted:}
}

