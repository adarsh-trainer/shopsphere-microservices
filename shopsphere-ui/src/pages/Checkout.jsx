import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import useCartStore from '../store/cartStore';
import { orderApi } from '../services/api';

export default function Checkout() {
  const navigate = useNavigate();
  const { items, clearCart, total } = useCartStore();
  const [address, setAddress] = useState('Bengaluru, Karnataka');
  const [submitting, setSubmitting] = useState(false);

  const handleCheckout = async () => {
    if (!items.length) return;
    setSubmitting(true);
    try {
      await orderApi.create({
        shippingAddress: address,
        items: items.map((item) => ({
          productId: item.productId,
          productName: item.productName,
          quantity: item.quantity,
          unitPrice: item.unitPrice
        }))
      });
      await clearCart();
      navigate('/orders');
    } catch (error) {
      console.error(error);
      alert('Checkout failed. Check backend logs.');
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <div className="mx-auto max-w-2xl rounded-xl bg-white p-8 shadow">
      <h1 className="text-3xl font-bold">Checkout</h1>
      <label className="mt-6 block text-sm font-medium text-slate-700">Shipping address</label>
      <textarea value={address} onChange={(e) => setAddress(e.target.value)} className="mt-2 w-full rounded-lg border border-slate-300 p-3" rows="4" />
      <div className="mt-6 flex items-center justify-between">
        <span className="text-lg text-slate-700">Order total</span>
        <span className="text-2xl font-bold">₹ {total().toFixed(2)}</span>
      </div>
      <button disabled={submitting || !items.length} onClick={handleCheckout} className="mt-6 rounded-lg bg-slate-900 px-5 py-3 font-medium text-white disabled:opacity-50">
        {submitting ? 'Placing order...' : 'Place order'}
      </button>
    </div>
  );
}
