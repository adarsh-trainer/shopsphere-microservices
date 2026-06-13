import { Link } from 'react-router-dom';
import { useEffect } from 'react';
import useCartStore from '../store/cartStore';

export default function Cart() {
  const { items, loadCart, removeFromCart, total } = useCartStore();

  useEffect(() => {
    loadCart();
  }, [loadCart]);

  return (
    <div>
      <h1 className="mb-6 text-3xl font-bold">Your Cart</h1>
      {items.length === 0 ? (
        <div className="rounded-xl bg-white p-8 shadow">
          <p className="text-slate-600">Your cart is empty.</p>
          <Link className="mt-4 inline-block rounded-lg bg-slate-900 px-4 py-2 text-white" to="/">Continue shopping</Link>
        </div>
      ) : (
        <div className="grid gap-6 lg:grid-cols-[1fr_320px]">
          <div className="space-y-4">
            {items.map((item) => (
              <div key={item.productId} className="flex items-center justify-between rounded-xl bg-white p-5 shadow">
                <div>
                  <h2 className="text-lg font-semibold">{item.productName}</h2>
                  <p className="text-sm text-slate-600">Qty: {item.quantity}</p>
                  <p className="text-sm text-slate-600">₹ {item.unitPrice}</p>
                </div>
                <button className="rounded-lg border border-red-300 px-4 py-2 text-red-600" onClick={() => removeFromCart(item.productId)}>Remove</button>
              </div>
            ))}
          </div>
          <div className="rounded-xl bg-white p-5 shadow">
            <h2 className="text-xl font-bold">Summary</h2>
            <div className="mt-4 flex justify-between text-slate-700">
              <span>Total</span>
              <span className="font-semibold">₹ {total().toFixed(2)}</span>
            </div>
            <Link to="/checkout" className="mt-6 block rounded-lg bg-slate-900 px-4 py-3 text-center font-medium text-white">Proceed to checkout</Link>
          </div>
        </div>
      )}
    </div>
  );
}
