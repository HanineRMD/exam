import 'package:http/http.dart' as http;
import 'dart:convert';
import 'package:flutter/material.dart';
void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Boutique App',
      theme: ThemeData(primarySwatch: Colors.blue),
      home: const CategoriesPage(),
    );
  }
}

class CategoriesPage extends StatefulWidget {
  const CategoriesPage({super.key});

  @override
  State<CategoriesPage> createState() => _CategoriesPageState();
}

class _CategoriesPageState extends State<CategoriesPage> {
  List<dynamic> categories = [];
  bool isLoading = true;
  String? errorMessage;

  // À remplacer par l'IP de votre machine
  final String apiGatewayUrl = 'http://172.19.176.39:8090';

  @override
  void initState() {
    super.initState();
    fetchCategories();
  }

  Future<void> fetchCategories() async {
    try {
      final response = await http.get(
        Uri.parse('$apiGatewayUrl/api/categories'),
      );
      if (response.statusCode == 200) {
        setState(() {
          categories = json.decode(response.body);
          isLoading = false;
        });
      } else {
        setState(() {
          errorMessage = 'Erreur: ${response.statusCode}';
          isLoading = false;
        });
      }
    } catch (e) {
      setState(() {
        errorMessage = 'Erreur: $e';
        isLoading = false;
      });
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Catégories')),
      body: isLoading
          ? const Center(child: CircularProgressIndicator())
          : errorMessage != null
          ? Center(child: Text(errorMessage!))
          : ListView.builder(
        itemCount: categories.length,
        itemBuilder: (context, index) {
          final category = categories[index];
          return ListTile(
            title: Text(category['nom']),
            onTap: () {
              Navigator.push(
                context,
                MaterialPageRoute(
                  builder: (context) => ProductsPage(
                    categoryId: category['id'],
                    categoryName: category['nom'],
                    apiGatewayUrl: apiGatewayUrl,
                  ),
                ),
              );
            },
          );
        },
      ),
    );
  }
}

class ProductsPage extends StatefulWidget {
  final int categoryId;
  final String categoryName;
  final String apiGatewayUrl;

  const ProductsPage({
    super.key,
    required this.categoryId,
    required this.categoryName,
    required this.apiGatewayUrl,
  });

  @override
  State<ProductsPage> createState() => _ProductsPageState();
}

class _ProductsPageState extends State<ProductsPage> {
  List<dynamic> products = [];
  bool isLoading = true;
  String? errorMessage;

  @override
  void initState() {
    super.initState();
    fetchProducts();
  }

  Future<void> fetchProducts() async {
    try {
      final response = await http.get(
        Uri.parse('${widget.apiGatewayUrl}/api/produits?categorieId=${widget.categoryId}'),
      );
      if (response.statusCode == 200) {
        setState(() {
          products = json.decode(response.body);
          isLoading = false;
        });
      } else {
        setState(() {
          errorMessage = 'Erreur: ${response.statusCode}';
          isLoading = false;
        });
      }
    } catch (e) {
      setState(() {
        errorMessage = 'Erreur: $e';
        isLoading = false;
      });
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text(widget.categoryName)),
      body: isLoading
          ? const Center(child: CircularProgressIndicator())
          : errorMessage != null
          ? Center(child: Text(errorMessage!))
          : products.isEmpty
          ? const Center(child: Text('Aucun produit'))
          : ListView.builder(
        itemCount: products.length,
        itemBuilder: (context, index) {
          final product = products[index];
          return Card(
            margin: const EdgeInsets.all(8),
            child: ListTile(
              title: Text(product['nom']),
              subtitle: Text('Prix: ${product['prix']} € | Stock: ${product['stock']}'),
              onTap: () {
                Navigator.push(
                  context,
                  MaterialPageRoute(
                    builder: (context) => ReviewsPage(
                      productId: product['id'],
                      productName: product['nom'],
                      apiGatewayUrl: widget.apiGatewayUrl,
                    ),
                  ),
                );
              },
            ),
          );
        },
      ),
    );
  }
}

class ReviewsPage extends StatefulWidget {
  final int productId;
  final String productName;
  final String apiGatewayUrl;

  const ReviewsPage({
    super.key,
    required this.productId,
    required this.productName,
    required this.apiGatewayUrl,
  });

  @override
  State<ReviewsPage> createState() => _ReviewsPageState();
}

class _ReviewsPageState extends State<ReviewsPage> {
  List<dynamic> reviews = [];
  bool isLoading = true;
  String? errorMessage;

  @override
  void initState() {
    super.initState();
    fetchReviews();
  }

  Future<void> fetchReviews() async {
    try {
      final response = await http.get(
        Uri.parse('${widget.apiGatewayUrl}/api/avis/${widget.productId}'),
      );
      if (response.statusCode == 200) {
        setState(() {
          reviews = json.decode(response.body);
          isLoading = false;
        });
      } else {
        setState(() {
          errorMessage = 'Erreur: ${response.statusCode}';
          isLoading = false;
        });
      }
    } catch (e) {
      setState(() {
        errorMessage = 'Erreur: $e';
        isLoading = false;
      });
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text('Avis: ${widget.productName}')),
      body: isLoading
          ? const Center(child: CircularProgressIndicator())
          : errorMessage != null
          ? Center(child: Text(errorMessage!))
          : reviews.isEmpty
          ? const Center(child: Text('Aucun avis pour ce produit'))
          : ListView.builder(
        itemCount: reviews.length,
        itemBuilder: (context, index) {
          final review = reviews[index];
          return Card(
            margin: const EdgeInsets.all(8),
            child: ListTile(
              title: Text(review['auteur']),
              subtitle: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  Text(
                    'Note: ${"★" * (review['note'] as num).toInt()}${"☆" * (5 - (review['note'] as num).toInt())}',
                  ),
                  Text(review['commentaire'] ?? ''),
                ],
              ),
            ),
          );
        },
      ),
    );
  }
}