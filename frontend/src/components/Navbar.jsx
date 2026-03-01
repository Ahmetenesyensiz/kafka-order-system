import { Link, useLocation } from 'react-router-dom';

export default function Navbar() {
  const location = useLocation();

  const isActive = (path) => location.pathname === path;

  return (
    <nav className="bg-slate-800 border-b border-slate-700">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div className="flex items-center justify-between h-16">
          <div className="flex items-center">
            <h1 className="text-2xl font-bold text-indigo-400">Order System</h1>
          </div>
          <div className="flex space-x-4">
            <Link
              to="/"
              className={`px-3 py-2 rounded-md text-sm font-medium transition-colors ${
                isActive('/')
                  ? 'bg-indigo-600 text-white'
                  : 'text-gray-300 hover:bg-slate-700 hover:text-white'
              }`}
            >
              Orders
            </Link>
            <Link
              to="/notifications"
              className={`px-3 py-2 rounded-md text-sm font-medium transition-colors ${
                isActive('/notifications')
                  ? 'bg-indigo-600 text-white'
                  : 'text-gray-300 hover:bg-slate-700 hover:text-white'
              }`}
            >
              Notifications
            </Link>
            <Link
              to="/inventory"
              className={`px-3 py-2 rounded-md text-sm font-medium transition-colors ${
                isActive('/inventory')
                  ? 'bg-indigo-600 text-white'
                  : 'text-gray-300 hover:bg-slate-700 hover:text-white'
              }`}
            >
              Inventory
            </Link>
          </div>
        </div>
      </div>
    </nav>
  );
}
