import { ArrowDownRight, ArrowUpRight, ClipboardList, Layers3, Package, ShoppingBag } from 'lucide-react'
import type { Section } from '../components/Sidebar'
import logo from '../utils/logo.jpg'
import logo2 from '../utils/logo_2.jpg'

type DashboardProps = { onNavigate: (section: Section) => void }

const destinations: { section: Section; index: string; title: string; description: string; icon: typeof Package }[] = [
  { section: 'articulos', index: '01', title: 'Artículos', description: 'Administra precios, cantidades y disponibilidad.', icon: Package },
  { section: 'categorias', index: '02', title: 'Categorías', description: 'Dale estructura a cada parte de tu catálogo.', icon: Layers3 },
  { section: 'productos', index: '03', title: 'Catálogo', description: 'Explora tu colección en una vista visual.', icon: ShoppingBag },
  { section: 'ordenes', index: '04', title: 'Órdenes', description: 'Consulta pedidos y gestiona sus detalles.', icon: ClipboardList },
]

export function DashboardPage({ onNavigate }: DashboardProps) {
  return <div className="welcome-page">
    <div className="welcome-meta"><span><i /> TU ESPACIO COMERCIAL</span><span>EST. 2026</span></div>
    <section className="welcome-hero"><div className="welcome-copy"><div className="welcome-visual" aria-hidden="true"><img src={logo} alt="Logo" /></div></div><div className="welcome-visual" aria-hidden="true"><img src={logo2} alt="Logo" /></div></section>
    <section className="workspace-links"><div className="workspace-heading"><div><p className="eyebrow">TU WORKSPACE</p><h2>¿A dónde vamos?</h2></div><span>ELIGE UN ESPACIO <ArrowDownRight aria-hidden="true" /></span></div><div className="destination-grid">{destinations.map(({ section, index, title, description, icon: Icon }) => <button className="destination-link" key={section} onClick={() => onNavigate(section)}><span className="destination-index">{index}</span><span className="destination-icon"><Icon aria-hidden="true" /></span><span className="destination-copy"><strong>{title}</strong><small>{description}</small></span><ArrowUpRight className="destination-arrow" aria-hidden="true" /></button>)}</div></section>
    
  </div>
}
