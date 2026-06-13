import { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import { productApi } from '../services/api';
import useCartStore from '../store/cartStore';

export default function ProductDetail() {
  const { id } = useParams();
  const [product, setProduct] = useState(null);
  const addToCart = useCartStore((state) => state.addToCart);

  useEffect(() => {
    productApi.getById(id).then((res) => setProduct(res.data)).catch(console.error);
  }, [id]);

  if (!product) return <div>Loading product...</div>;

  return (
    <div className="rounded-xl bg-white p-8 shadow">
      <div className="grid gap-8 md:grid-cols-2">
        <div className="h-80 rounded-xl bg-slate-200" />
        <div>
          <h1 className="text-3xl font-bold text-slate-900">{product.name}</h1>
          <p className="mt-2 text-slate-600">{product.category} • {product.brand}</p>
          <p className="mt-6 text-slate-700">{product.description}</p>
          <p className="mt-6 text-3xl font-bold">₹ {product.price}</p>
          <p className="mt-2 text-sm text-slate-500">Available stock: {product.stockQuantity}</p>
          <button className="mt-6 rounded-lg bg-slate-900 px-5 py-3 font-medium text-white" onClick={() => addToCart(product)}>Add to cart</button>
        </div>
      </div>
    </div>
  );
}
