package assignment8;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ArticleManager {
	private List<Article> articles = new ArrayList<>();
	public void addArticle(Article article) {
		articles.add(article);
	}
	
	// 1. List all articles from a specific year
	public List<Article> getArticlesByYear(int year){
		return articles.stream().filter(a-> a.getYearOfPublishing()==year).collect(Collectors.toList());
	}
	// 2. List all articles by subject
	public Map<String, List<Article>> getArticlesBySubject(){
		return articles.stream().collect(Collectors.groupingBy(Article::getSubject));
	}
	// 3. Count the articles by Subject
	public Map<String, Long> countArticlesBySubject(){
		System.out.println();
		return articles.stream().collect(Collectors.groupingBy(Article::getSubject, Collectors.counting()));
	}
	// 4. List articles with more than 10k views
	public List<Article> getHighViewArticles(){
		return articles.stream().filter(a->a.getNoOfViews()>10000).collect(Collectors.toList());
	}
	
	// 5. Print the top 5 trending articles (by views)
	public List<Article> getTopTrendingArticles(){
		return articles.stream().sorted(Comparator.comparingInt(Article::getNoOfViews).reversed()).limit(5).collect(Collectors.toList());
	}
	
}