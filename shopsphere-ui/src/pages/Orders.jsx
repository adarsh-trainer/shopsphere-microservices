import { useEffect, useState } from 'react';
import { orderApi } from '../services/api';

export default function Orders() {
  const [orders, setOrders] = useState([]);

  useEffect(() => {
    orderApi.getAll().then((res) => setOrders(res.data || [])).catch(console.error);
  }, []);

  return (
    <div>
      <h1 className="mb-6 text-3xl font-bold">Orders</h1>
      <div className="space-y-4">
        {orders.map((order) => (
          <div key={order.id} className="rounded-xl bg-white p-5 shadow">
            <div className="flex flex-wrap items-center justify-between gap-4">
              <div>
                <p className="text-sm text-slate-500">Order ID</p>
                <p className="font-semibold text-slate-900">{order.id}</p>
              </div>
              <div>
                <p className="text-sm text-slate-500">Status</p>
                <p className="font-semibold">{order.status}</p>
              </div>
              <div>
                <p className="text-sm text-slate-500">Total</p>
                <p className="font-semibold">₹ {order.totalAmount}</p>
              </div>
            </div>
          </div>
        ))}
        {orders.length === 0 && <div className="rounded-xl bg-white p-6 shadow text-slate-600">No orders yet.</div>}
      </div>
    </div>
  );
}
