import { useState, useEffect } from 'react';
import { inventoryService } from '../services/inventoryService';

export default function InventoryPage() {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  const fetchProducts = async () => {
    setLoading(true);
    setError(null);
    try {
      const response = await inventoryService.getAllProducts();
      setProducts(response.data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchProducts();
  }, []);

  const getStockColor = (quantity) => {
    if (quantity > 50) return 'text-green-400 bg-green-500/10 border-green-500/20';
    if (quantity >= 20) return 'text-yellow-400 bg-yellow-500/10 border-yellow-500/20';
    return 'text-red-400 bg-red-500/10 border-red-500/20';
  };

  const getStockStatus = (quantity) => {
    if (quantity > 50) return 'In Stock';
    if (quantity >= 20) return 'Low Stock';
    return 'Critical';
  };

  return (
    <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
      <div className="flex items-center justify-between mb-8">
        <h1 className="text-3xl font-bold text-white">Inventory</h1>
        <button
          onClick={fetchProducts}
          className="px-4 py-2 bg-indigo-600 text-white rounded-lg hover:bg-indigo-700 transition-colors"
        >
          Refresh
        </button>
      </div>

      {/* Error Message */}
      {error && (
        <div className="bg-red-500/10 border border-red-500/20 text-red-400 px-4 py-3 rounded-lg mb-8">
          {error}
        </div>
      )}

      {/* Loading State */}
      {loading && (
        <div className="text-center py-12">
          <div className="inline-block animate-spin rounded-full h-12 w-12 border-b-2 border-indigo-500"></div>
          <p className="text-gray-400 mt-4">Loading inventory...</p>
        </div>
      )}

      {/* Empty State */}
      {!loading && products.length === 0 && (
        <div className="text-center py-12">
          <p className="text-gray-400">No products in inventory.</p>
        </div>
      )}

      {/* Products Grid */}
      {!loading && products.length > 0 && (
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
          {products.map((product) => (
            <div
              key={product.id}
              className="bg-slate-800 rounded-lg p-6 border border-slate-700 hover:border-indigo-500 transition-colors"
            >
              <div className="flex items-start justify-between mb-4">
                <div>
                  <h3 className="text-lg font-semibold text-white">{product.productName}</h3>
                  <p className="text-sm text-gray-400 font-mono">{product.productCode}</p>
                </div>
                <span
                  className={`px-3 py-1 rounded-full text-xs font-medium border ${getStockColor(
                    product.quantity
                  )}`}
                >
                  {getStockStatus(product.quantity)}
                </span>
              </div>

              <div className="space-y-3">
                <div className="flex justify-between items-center">
                  <span className="text-gray-400">Available Stock</span>
                  <span className={`text-2xl font-bold ${getStockColor(product.quantity).split(' ')[0]}`}>
                    {product.quantity}
                  </span>
                </div>

                <div className="flex justify-between items-center">
                  <span className="text-gray-400">Reserved</span>
                  <span className="text-white font-semibold">{product.reservedQuantity}</span>
                </div>

                <div className="pt-3 border-t border-slate-700">
                  <div className="flex justify-between items-center">
                    <span className="text-gray-400">Price</span>
                    <span className="text-indigo-400 text-xl font-bold">${product.price}</span>
                  </div>
                </div>

                {product.updatedAt && (
                  <div className="text-xs text-gray-500 pt-2">
                    Updated: {new Date(product.updatedAt).toLocaleString()}
                  </div>
                )}
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}
