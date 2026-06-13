import { Link } from 'react-router-dom';
import useCartStore from '../store/cartStore';

export default function Navbar() {
  const items = useCartStore((state) => state.items);

  return (
    <header className="bg-slate-900 text-white shadow">
      <div className="mx-auto flex max-w-6xl items-center justify-between px-4 py-4">
        <Link to="/" className="text-2xl font-bold">ShopSphere</Link>
        <nav className="flex items-center gap-6 text-sm">
          <Link to="/">Home</Link>
          <Link to="/orders">Orders</Link>
          <Link to="/cart">Cart ({items.length})</Link>
        </nav>
      </div>
    </header>
  );
}
