package assignment8;

import java.util.HashSet;
import java.util.Set;

public class ArticleMain {
	public static void main(String[] args) {
		ArticleManager manager = new ArticleManager();
		
		// Sample Data
		manager.addArticle(new Article(1, "Java", 2023, 12000, new HashSet<>(Set.of("Programming", "Tech"))));
        manager.addArticle(new Article(2, "Python", 2022, 15000, new HashSet<>(Set.of("Programming"))));
        manager.addArticle(new Article(3, "Healthcare", 2023, 8000, new HashSet<>(Set.of("Health", "Wellness"))));
        manager.addArticle(new Article(4, "Java", 2023, 20000, new HashSet<>(Set.of("Programming", "Tutorial"))));
        manager.addArticle(new Article(5, "Politics", 2021, 5000, new HashSet<>(Set.of("Current Events"))));
        manager.addArticle(new Article(6, "Sports", 2023, 25000, new HashSet<>(Set.of("Lifestyle"))));
        manager.addArticle(new Article(7, "Python", 2023, 11000, new HashSet<>(Set.of("Programming"))));
        manager.addArticle(new Article(8, "AI", 2023, 30000, new HashSet<>(Set.of("Tech", "AI"))));
        manager.addArticle(new Article(9, "Finance", 2022, 18000, new HashSet<>(Set.of("Economics"))));
        manager.addArticle(new Article(10, "Science", 2023, 22000, new HashSet<>(Set.of("Research"))));
        // 1. List all articles from 2023
        System.out.println("---Articles from 2023---");
        manager.getArticlesByYear(2023).forEach(System.out::println);

        System.out.println();
        // 2. List all articles by subject
        System.out.println("---Articles by Subject---");
        manager.getArticlesBySubject().forEach((subject,list)->{
        	System.out.println("Subject:"+subject);
        	list.forEach(System.out::println);
        	System.out.println();
        });
        System.out.println();
        
        // 3. Count articles by Subject
        System.out.println("---Article Count by Subject---");
        manager.countArticlesBySubject().forEach((subject,count)->
        	System.out.println("Subject: "+subject+", Count: "+count));
        System.out.println();
        
        // 4. List articles with more than 10k views
        System.out.println("---Article with >10,000 Views---");
        manager.getHighViewArticles().forEach(System.out::println);
        System.out.println();
        
        // 5. Print top 5 trending articles
        System.out.println("---Top 5 Trending Articles---");
        manager.getTopTrendingArticles().forEach(System.out::println);
        
        
        
        
        
	}
}
