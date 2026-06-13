import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { productApi } from '../services/api';
import useCartStore from '../store/cartStore';

export default function Home() {
  const [products, setProducts] = useState([]);
  const [error, setError] = useState('');
  const addToCart = useCartStore((state) => state.addToCart);

  useEffect(() => {
    const load = async () => {
      try {
        const res = await productApi.getAll({ page: 0, size: 50 });
        setProducts(res.data.content || []);
      } catch (e) {
        console.error(e);
        setError('Unable to load products. Seed products from README after startup.');
      }
    };

    load();
  }, []);

  return (
    <div>
      <div className="mb-8 flex items-end justify-between">
        <div>
          <h1 className="text-3xl font-bold text-slate-900">Products</h1>
          <p className="mt-2 text-slate-600">
            Local demo storefront running through the API gateway.
          </p>
        </div>
      </div>

      {error && (
        <div className="mb-6 rounded bg-amber-100 p-4 text-amber-800">
          {error}
        </div>
      )}

      <div className="grid gap-6 sm:grid-cols-2 lg:grid-cols-3">
        {products.map((product) => (
          <div key={product.id} className="rounded-xl bg-white p-5 shadow">
            <img
              src={product.imageUrl || 'https://picsum.photos/seed/fallback/400/300'}
              alt={product.name}
              className="mb-3 h-40 w-full rounded-lg object-cover bg-slate-200"
              onError={(e) => {
                e.currentTarget.src = 'https://picsum.photos/seed/fallback/400/300';
              }}
            />

            <h2 className="text-lg font-semibold text-slate-900">
              {product.name}
            </h2>

            <p className="mt-1 text-sm text-slate-600">
              {product.category || 'General'} • {product.brand || 'Brand'}
            </p>

            <p className="mt-3 line-clamp-3 text-sm text-slate-600">
              {product.description || 'No description provided.'}
            </p>

            <div className="mt-4 flex items-center justify-between">
              <span className="text-xl font-bold text-slate-900">
                ₹ {product.price}
              </span>
              <span className="text-sm text-slate-500">
                Stock: {product.stockQuantity}
              </span>
            </div>

            <div className="mt-4 flex gap-3">
              <Link
                className="rounded-lg border border-slate-300 px-4 py-2 text-sm font-medium"
                to={`/product/${product.id}`}
              >
                View
              </Link>

              <button
                className="rounded-lg bg-slate-900 px-4 py-2 text-sm font-medium text-white"
                onClick={() => addToCart(product)}
              >
                Add to cart
              </button>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}