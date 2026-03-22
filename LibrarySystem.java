import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/**
 * 图书馆管理系统核心类
 * 演示：ArrayList、HashSet、HashMap、迭代器 的使用
 */
public class LibrarySystem {
    // 1. ArrayList：按添加顺序存储所有图书
    private final ArrayList<book> bookList;
    // 2. HashSet：存储唯一体裁，自动去重
    private final HashSet<String> genreSet;
    // 3. HashMap：key=图书ID，value=图书对象，O(1)快速查找
    private final HashMap<Integer, book> bookMap;

    // 初始化集合
    public LibrarySystem() {
        bookList = new ArrayList<>();
        genreSet = new HashSet<>();
        bookMap = new HashMap<>();
    }

    /**
     * 添加图书：同时维护三个集合
     * @param book 待添加的图书
     */
    public void addBook(book book) {
        if (book == null) {
            System.out.println("图书不能为空！");
            return;
        }
        // ArrayList：按顺序添加
        bookList.add(book);
        // HashMap：ID作为key，快速存储
        bookMap.put(book.getId(), book);
        // HashSet：自动去重，只保留唯一体裁
        genreSet.add(book.getGenre());
        System.out.println("✅ 图书添加成功：" + book.getTitle());
    }

    /**
     * 根据关键词删除图书（标题包含关键词）
     * 使用迭代器遍历，避免并发修改异常
     * @param keyword 匹配关键词
     */
    public void removeBooksByKeyword(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            System.out.println("关键词不能为空！");
            return;
        }

        System.out.println("\n正在删除标题包含【" + keyword + "】的图书...");
        // 迭代器：安全遍历并删除集合元素
        Iterator<book> iterator = bookList.iterator();
        boolean isRemoved = false;

        while (iterator.hasNext()) {
            book book = iterator.next();
            // 判断标题是否包含关键词
            if (book.getTitle().contains(keyword)) {
                // 1. 从ArrayList中删除
                iterator.remove();
                // 2. 从HashMap中删除
                bookMap.remove(book.getId());
                isRemoved = true;
                System.out.println("🗑️ 已删除：" + book);
            }
        }

        // 重新更新体裁集合（删除图书后，体裁可能失效）
        updateGenreSet();

        if (!isRemoved) {
            System.out.println("未找到包含该关键词的图书！");
        }
    }

    /**
     * 更新体裁集合：遍历现有图书，重新生成唯一体裁
     */
    private void updateGenreSet() {
        genreSet.clear();
        for (book book : bookList) {
            genreSet.add(book.getGenre());
        }
    }

    /**
     * 展示图书馆当前所有状态
     */
    public void displayStatus() {
        System.out.println("\n==================== 图书馆状态 ====================");
        // 1. 打印ArrayList：所有图书（按添加顺序）
        System.out.println("1. 图书列表（ArrayList，按添加顺序）：");
        if (bookList.isEmpty()) {
            System.out.println("   暂无图书");
        } else {
            for (book book : bookList) {
                System.out.println("   " + book);
            }
        }

        // 2. 打印HashSet：唯一体裁
        System.out.println("\n2. 图书体裁（HashSet，自动去重）：");
        if (genreSet.isEmpty()) {
            System.out.println("   暂无体裁");
        } else {
            System.out.println("   " + genreSet);
        }

        // 3. 打印HashMap：ID-图书映射
        System.out.println("\n3. 图书索引（HashMap，ID快速查找）：");
        if (bookMap.isEmpty()) {
            System.out.println("   暂无索引");
        } else {
            bookMap.forEach((id, book) -> System.out.println("   ID=" + id + " → " + book.getTitle()));
        }
        System.out.println("====================================================\n");
    }

    // 测试主方法
    public static void main(String[] args) {
        // 1. 创建图书馆系统
        LibrarySystem library = new LibrarySystem();

        // 2. 添加测试图书
        library.addBook(new book(101, "Java编程思想", "编程"));
        library.addBook(new book(102, "红楼梦", "古典文学"));
        library.addBook(new book(103, "Java核心技术", "编程"));
        library.addBook(new book(104, "西游记", "古典文学"));
        library.addBook(new book(105, "三体", "科幻"));

        // 3. 展示初始状态
        library.displayStatus();

        // 4. 按关键词删除图书
        library.removeBooksByKeyword("Java");

        // 5. 展示删除后状态
        library.displayStatus();
    }
}