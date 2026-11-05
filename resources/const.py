from typing import NamedTuple, Optional, Literal


class Rock(NamedTuple):
    category: str
    sand: str

class MetalItem(NamedTuple):
    type: Literal['ingot', 'part', 'all', 'weathering']
    parent_model: str | None
    mold: bool

class Metal(NamedTuple):
    type: Literal['ingot', 'part', 'all']
    weathering: bool

    def has(self, item: MetalItem) -> bool:
        if item.type == 'weathering':
            return self.weathering
        if item.type == 'all':
            return self.type == 'all'
        if item.type == 'part':
            return self.type in ('all', 'part')
        if item.type == 'ingot':
            return True


class Ore(NamedTuple):
    metal: Optional[str]
    graded: bool
    required_tool: str
    tag: str
    dye_color: Optional[str] = None
    simple_blocks: bool = False

ROCKS: dict[str, Rock] = {
    'granite': Rock('igneous_intrusive', 'white'),
    'diorite': Rock('igneous_intrusive', 'white'),
    'gabbro': Rock('igneous_intrusive', 'black'),
    'shale': Rock('sedimentary', 'black'),
    'claystone': Rock('sedimentary', 'brown'),
    'limestone': Rock('sedimentary', 'white'),
    'conglomerate': Rock('sedimentary', 'green'),
    'dolomite': Rock('sedimentary', 'black'),
    'chert': Rock('sedimentary', 'yellow'),
    'chalk': Rock('sedimentary', 'white'),
    'tuff': Rock('sedimentary', 'black'),
    'rhyolite': Rock('igneous_extrusive', 'red'),
    'basalt': Rock('igneous_extrusive', 'red'),
    'andesite': Rock('igneous_extrusive', 'red'),
    'dacite': Rock('igneous_extrusive', 'yellow'),
    'quartzite': Rock('metamorphic', 'white'),
    'slate': Rock('metamorphic', 'yellow'),
    'phyllite': Rock('metamorphic', 'brown'),
    'schist': Rock('metamorphic', 'green'),
    'gneiss': Rock('metamorphic', 'green'),
    'marble': Rock('metamorphic', 'yellow')
}

METALS: dict[str, Metal] = {
    'tungsten': Metal('ingot', False),
    'uranium': Metal('ingot', False),
    'aluminum': Metal('ingot', False),
    'lead': Metal('ingot', False),
    'antimony': Metal('ingot', False)
}

ORES: dict[str, Ore] = {
    'monazite': Ore(None, False, 'copper', 'monazite'),
    'pitchblende': Ore('uranium', True, 'copper', 'uranium'),
    'wolframite': Ore('tungsten', True, 'copper', 'tungsten'),
    'bauxite': Ore('aluminum', True, 'copper', 'aluminum'),
    'galena': Ore('lead', True, 'copper', 'lead'),
    'stibnite': Ore('antimony', True, 'copper', 'antimony')
}

ORE_GRADES = ('poor', 'normal', 'rich')

def lang(key: str, *args) -> str:
    return ((key % args) if len(args) > 0 else key).replace('_', ' ').replace('/', ' ').strip().title()